"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and game state management."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Initialize game entities
        self.ball = Ball(
            position=(screen_width // 2, screen_height // 2),
            radius=10,
            color=(255, 255, 255),
            speed=(4.0, -4.0)
        )
        
        self.paddle = Paddle(
            position=(screen_width // 2, screen_height - 30),
            width=80,
            height=10,
            color=(255, 255, 255),
            speed=6
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_margin = 5
        brick_rows = 5
        brick_cols = 10
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = col * (brick_width + brick_margin) + brick_margin
                y = row * (brick_height + brick_margin) + brick_margin + 50
                brick_color = (
                    255,
                    100 + row * 20,
                    100 + row * 20
                )
                self.bricks.append(
                    Brick(
                        position=(x, y),
                        width=brick_width,
                        height=brick_height,
                        color=brick_color
                    )
                )
        
        self.score = Score()
        self.running = False

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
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
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
            
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Check collisions
            self._handle_collisions()
            
            # Draw everything
            self.screen.fill((0, 0, 0))
            self._draw_entities()
            pygame.display.flip()
            
            # Cap the frame rate
            clock.tick(60)
        
        pygame.quit()

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Ball and wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Ball and paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            new_speed = handle_ball_collision(
                self.ball.rect,
                self.paddle.rect,
                tuple(self.ball.speed)
            )
            self.ball.speed = list(new_speed)
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                new_speed = handle_ball_collision(
                    self.ball.rect,
                    brick.rect,
                    tuple(self.ball.speed)
                )
                self.ball.speed = list(new_speed)
                self.score.update(10)
                break  # Only process first collision per frame

    def _draw_entities(self) -> None:
        """Draw all game entities on the screen."""
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (self.ball.rect.centerx, self.ball.rect.centery),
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