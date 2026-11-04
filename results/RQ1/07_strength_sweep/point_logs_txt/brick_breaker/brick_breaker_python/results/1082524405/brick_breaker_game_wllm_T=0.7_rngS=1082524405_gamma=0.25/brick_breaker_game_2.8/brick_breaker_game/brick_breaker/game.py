"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializing game entities and
coordinating their interactions according to the game rules.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with screen dimensions and create game entities.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(rows):
            color = colors[row % len(colors)]
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state, 
        checks for collisions, and renders the game.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle wall collisions
            wall_hit = handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
            if wall_hit != 'none':
                if wall_hit in ['left', 'right']:
                    self.ball.bounce('horizontal')
                elif wall_hit in ['top', 'bottom']:
                    self.ball.bounce('vertical')
            
            # Handle ball-paddle collision
            collision_occurred, bounce_direction = handle_ball_paddle_collision(self.ball, self.paddle)
            if collision_occurred:
                self.ball.bounce(bounce_direction)
            
            # Handle ball-brick collisions
            for brick in self.bricks:
                collision_occurred, bounce_direction = handle_ball_brick_collision(self.ball, brick)
                if collision_occurred:
                    self.ball.bounce(bounce_direction)
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(self.bricks):
                print("Congratulations! You won!")
                self.running = False
            
            # Check loss condition
            if self.score.is_loss(self.ball.rect.y, self.screen_height):
                print("Game Over! You lost.")
                self.running = False
            
            # Render everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (self.ball.rect.centerx, self.ball.rect.centery),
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
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(60)
        
        # Clean up
        pygame.quit()