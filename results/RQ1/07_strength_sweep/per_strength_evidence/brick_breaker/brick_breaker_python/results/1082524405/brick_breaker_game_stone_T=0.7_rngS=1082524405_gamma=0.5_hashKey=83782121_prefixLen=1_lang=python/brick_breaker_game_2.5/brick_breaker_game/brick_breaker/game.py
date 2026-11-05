"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, initializing all game components
and managing the overall game state and flow.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, initializes all game components,
    and handles the coordination between different game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game components
        self.ball = None
        self.paddle = None
        self.bricks = []
        self.score = None
        
        # Game state
        self.running = False
        
        # Initialize game components
        self._initialize_game()

    def _initialize_game(self) -> None:
        """
        Initialize all game components including ball, paddle, bricks, and score.
        """
        # Initialize ball
        ball_x = self.screen_width // 2
        ball_y = self.screen_height // 2
        self.ball = Ball(ball_x, ball_y)
        
        # Initialize paddle
        paddle_x = self.screen_width // 2
        paddle_y = self.screen_height - 50
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Initialize bricks
        self._create_bricks()
        
        # Initialize score
        self.score = Score()

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution flow, processing events,
        updating game state, and rendering graphics.
        """
        self.running = True
        
        # Game clock for consistent frame rate
        clock = pygame.time.Clock()
        
        while self.running:
            # Process events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
                
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            clock.tick(60)  # 60 FPS
            
        # Quit pygame when done
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        self._handle_wall_collisions()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
        
        # Update score
        self.score.update(self.bricks)
        
        # Check for game over conditions
        if self.score.is_game_over(self.ball.y, self.screen_height):
            self.running = False
            
        # Check for win condition
        if self.score.is_game_won(len(self.bricks)):
            self.running = False

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        """
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Bottom wall (ball missed)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.ball.bounce('vertical')

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()