"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, initializes all game components,
    and handles the coordination between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
        
        # Game state
        self.running = False
        self.game_over = False
        self.game_won = False

    def _create_bricks(self) -> None:
        """
        Create the initial set of bricks for the game.
        
        Creates a grid of bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_events(self) -> None:
        """
        Handle pygame events such as keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _handle_input(self) -> None:
        """
        Handle player input for paddle movement.
        """
        keys = pygame.key.get_pressed()
        
        # Move paddle based on key presses
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            self.paddle.move('left')
        if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            self.paddle.move('right')

    def _update_game_state(self) -> None:
        """
        Update the game state including positions and collision handling.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions
        # Ball with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball with bricks
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_game_won(len(self.bricks)):
            self.game_over = True
            self.game_won = True
            
        # Check if ball is missed (falls below paddle)
        if self.ball.y > self.screen_height:
            self.game_over = True
            self.game_won = False

    def _draw_game_objects(self) -> None:
        """
        Draw all visible game objects to the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(self.screen, brick.get_color(), brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            font = pygame.font.Font(None, 72)
            if self.game_won:
                text = font.render("You Win!", True, (0, 255, 0))
            else:
                text = font.render("Game Over", True, (255, 0, 0))
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(text, text_rect)
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Handle input
            self._handle_input()
            
            # Update game state
            if not self.game_over:
                self._update_game_state()
            
            # Draw everything
            self._draw_game_objects()
            
            # Control game speed
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()