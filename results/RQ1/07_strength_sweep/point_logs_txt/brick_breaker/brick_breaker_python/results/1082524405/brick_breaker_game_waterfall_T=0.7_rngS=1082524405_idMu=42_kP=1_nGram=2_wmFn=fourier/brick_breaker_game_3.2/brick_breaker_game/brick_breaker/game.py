"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score components to create a complete gameplay experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    ball_paddle_collision,
    ball_brick_collision,
    ball_wall_collision
)
from .score import Score


class Game:
    """
    Orchestrates the main game loop and coordinates all game components.
    
    This class manages the game's lifecycle, including initialization,
    updating game state, handling collisions, and rendering the game.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Set up game clock
        self.clock = pygame.time.Clock()
        
        # Initialize game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Set up game state
        self.running = False
        self.lives = 3
        self.game_over = False
        self.won = False
        
    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        # Calculate total brick area
        total_width = brick_cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) // 2
        
        # Create bricks
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                brick = Brick(x, y, brick_width, brick_height, color, 10)
                self.bricks.append(brick)
        
        # Set max score based on number of bricks
        self.score.set_max_score(len(self.bricks) * 10)
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game lifecycle including input processing,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Check wall collisions
            wall_collisions = ball_wall_collision(
                self.ball.rect, 
                self.screen_width, 
                self.screen_height
            )
            
            # Handle wall collisions
            if wall_collisions['left'] or wall_collisions['right']:
                self.ball.bounce(horizontal=True)
            if wall_collisions['top']:
                self.ball.bounce(vertical=True)
            if wall_collisions['bottom']:
                # Lose a life
                self.lives -= 1
                if self.lives <= 0:
                    self.game_over = True
                else:
                    # Reset ball position
                    self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
            # Check paddle collision
            if ball_paddle_collision(self.ball.rect, self.paddle.rect):
                self.ball.bounce(vertical=True)
            
            # Check brick collisions
            for brick in self.bricks:
                if not brick.destroyed:
                    if ball_brick_collision(self.ball.rect, brick.rect):
                        brick.destroy()
                        self.ball.bounce(vertical=True)
                        self.score.update(brick.points)
                        break  # Only one collision per frame
            
            # Check win condition
            if self.score.is_win():
                self.won = True
                self.game_over = True
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Black background
            
            # Draw ball
            pygame.draw.circle(
                self.screen, 
                self.ball.color, 
                (int(self.ball.x), int(self.ball.y)), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen, 
                self.paddle.color, 
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen, 
                        brick.color, 
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            self.screen.blit(lives_text, (10, 50))
            
            # Draw game over or win message
            if self.game_over:
                if self.won:
                    message = "You Win!"
                else:
                    message = "Game Over"
                
                game_over_font = pygame.font.Font(None, 72)
                game_over_text = game_over_font.render(message, True, (255, 255, 255))
                text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
                self.screen.blit(game_over_text, text_rect)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit Pygame when game ends
        pygame.quit()