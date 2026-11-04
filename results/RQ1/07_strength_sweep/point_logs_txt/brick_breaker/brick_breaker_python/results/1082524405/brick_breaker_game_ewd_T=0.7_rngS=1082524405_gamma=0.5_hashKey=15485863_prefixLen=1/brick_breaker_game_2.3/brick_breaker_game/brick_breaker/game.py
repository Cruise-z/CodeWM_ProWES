"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from brick_breaker.score import Score


class Game:
    """Main game class that orchestrates the brick breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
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

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255),   # Blue
            (75, 0, 130),  # Indigo
            (238, 130, 238) # Violet
        ]
        
        for row in range(7):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, colors[row])
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handles events,
        updates game state, and renders the display.
        """
        running = True
        
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Keep paddle within screen bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Check brick collisions
            for brick in self.bricks:
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.add_points(10)
                    
            # Check win condition
            if all(brick.destroyed for brick in self.bricks):
                self.score.set_win()
                
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                self.ball.get_position(),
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
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score and lives
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            self.screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
            
        # Quit Pygame
        pygame.quit()