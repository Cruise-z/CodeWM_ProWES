"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, initializing all game components
and managing the flow of gameplay.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the initialization of game components, the main game loop,
    and the coordination of game events such as collisions and scoring.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Store screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Initialize game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_start_x = brick_padding
        brick_start_y = 50
        
        for row in range(8):
            for col in range(10):
                x = brick_start_x + col * (brick_width + brick_padding)
                y = brick_start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state flags
        self.running = False
        self.game_won = False
        self.game_lost = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events, updating
        game state, and rendering the screen until the game ends.
        """
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
            
            # Update game state if game is not won or lost
            if not self.game_won and not self.game_lost:
                # Move the ball
                self.ball.move()
                
                # Check for collisions
                self._handle_collisions()
                
                # Update score
                self.score.update(self.bricks)
                
                # Check win condition
                if self.score.is_game_won(len(self.bricks)):
                    self.game_won = True
                
                # Check loss condition
                if self.score.is_game_lost(self.ball.y, self.screen_height):
                    self.game_lost = True
            
            # Render everything
            self._render()
            
            # Control game speed
            pygame.time.Clock().tick(60)
        
        # Quit Pygame
        pygame.quit()

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This private method checks for collisions between the ball and other
        game objects, then calls appropriate response handlers.
        """
        # Check ball-paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check ball-brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process one collision per frame for simplicity

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        This private method clears the screen and draws all visible game objects.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose messages
        if self.game_won:
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
        elif self.game_lost:
            lose_text = font.render("Game Over!", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(lose_text, text_rect)
        
        # Update the display
        pygame.display.flip()