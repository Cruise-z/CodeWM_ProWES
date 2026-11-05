"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_brick_collision,
    check_paddle_collision,
    handle_ball_paddle_collision
)
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and interactions."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 30
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(rows):
            color = colors[row % len(colors)]
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            str: A message indicating the game result.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Check collisions
            # Ball with walls
            if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.rect.top <= 0:
                self.ball.bounce('vertical')
            
            # Ball with paddle
            if check_paddle_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball with bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    if check_collision(self.ball, brick):
                        handle_ball_brick_collision(self.ball, brick)
                        brick.destroy()
                        self.score.update(10)
                        break  # Only process first collision
            
            # Check win condition
            if self.score.is_game_won(self.bricks):
                self.running = False
                return "Congratulations! You won!"
            
            # Check game over condition
            if self.score.is_game_over(self.ball.rect.y, self.screen_height):
                self.running = False
                return "Game Over! Try again."
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen,
                self.ball.color,
                (self.ball.rect.centerx, self.ball.rect.centery),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                self.paddle.color,
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score
            score_text = self.score.font.render(
                f"Score: {self.score.get_score()}",
                True,
                (255, 255, 255)
            )
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()
        return "Game completed successfully"