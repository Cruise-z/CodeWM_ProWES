"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    resolve_ball_paddle_collision,
    resolve_ball_brick_collision,
    resolve_wall_collision
)
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle and interactions."""

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((int(screen_width), int(screen_height)))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=10.0,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 40.0,
            y=screen_height - 30.0,
            width=80.0,
            height=10.0,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = 30.0
        brick_offset_y = 60.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                brick_x = brick_offset_x + col * (brick_width + brick_padding)
                brick_y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(brick_x, brick_y, brick_width, brick_height, color))
        
        # Score tracking
        self.score = Score(0, len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            str: A message indicating the game result.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            self.paddle.set_bounds(0, self.screen_width - self.paddle.width)
            
            # Update ball position
            self.ball.move()
            
            # Check for collisions
            self._handle_collisions()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
            
            # Check win/lose conditions
            if self.score.game_over:
                self.running = False
        
        # Clean up
        pygame.quit()
        
        if self.score.win:
            return "Congratulations! You won!"
        else:
            return "Game Over! Better luck next time!"

    def _handle_collisions(self) -> None:
        """Handle all collision logic in the game."""
        # Wall collisions
        horizontal_bounce, vertical_bounce = resolve_wall_collision(
            self.ball.get_rect(),
            self.screen_width,
            self.screen_height
        )
        
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Paddle collision
        if check_collision(
            self.ball.get_rect().tuples(),
            self.paddle.get_rect().tuples()
        ):
            horizontal_bounce, vertical_bounce = resolve_ball_paddle_collision(
                self.ball.get_rect(),
                self.paddle.get_rect()
            )
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(
                self.ball.get_rect().tuples(),
                brick.get_rect().tuples()
            ):
                horizontal_bounce, vertical_bounce = resolve_ball_brick_collision(
                    self.ball.get_rect(),
                    brick.get_rect()
                )
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                brick.destroy()
                self.score.update(points=10, brick_destroyed=True)
                break  # Only handle one collision per frame for simplicity

    def _draw(self) -> None:
        """Draw all game objects to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.get_rect()
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.get_rect()
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()