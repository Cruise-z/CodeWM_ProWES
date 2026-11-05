"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_paddle_collision,
    check_brick_collision,
    resolve_ball_paddle_collision,
    resolve_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(
            screen_width // 2 - 40,
            screen_height - 30,
            80.0,
            10.0,
            7.0
        )
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (10 * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                points = 10 + (row * 5)
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        self.font = None

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            str: A message indicating the game has ended.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.font = pygame.font.SysFont(None, 36)
        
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
            paddle_pos = self.paddle.get_position()
            if paddle_pos[0] < 0:
                self.paddle.set_position(0, paddle_pos[1])
            elif paddle_pos[0] + self.paddle.width > self.screen_width:
                self.paddle.set_position(
                    self.screen_width - self.paddle.width,
                    paddle_pos[1]
                )
            
            # Move the ball
            self.ball.move()
            
            # Check collisions
            self._handle_collisions()
            
            # Draw everything
            screen.fill((0, 0, 0))
            self._draw_ball(screen)
            self._draw_paddle(screen)
            self._draw_bricks(screen)
            self._draw_score(screen)
            
            pygame.display.flip()
            self.clock.tick(60)
        
        pygame.quit()
        return "Game completed successfully"

    def _handle_collisions(self) -> None:
        """Handle all collision detection and response."""
        # Get bounding boxes
        ball_bbox = self.ball.get_bounding_box()
        paddle_bbox = self.paddle.get_bounding_box()
        
        # Check paddle collision
        if check_paddle_collision(
            *ball_bbox,
            *paddle_bbox
        ):
            # Resolve collision
            ball_pos = self.ball.get_position()
            paddle_pos = self.paddle.get_position()
            new_dx, new_dy = resolve_ball_paddle_collision(
                *ball_bbox,
                *paddle_bbox,
                self.ball.dx,
                self.ball.dy
            )
            self.ball.dx = new_dx
            self.ball.dy = new_dy
            
            # Add a little randomness to prevent predictable bounces
            import random
            if abs(new_dy) < 3:
                self.ball.dy = -random.uniform(3, 5)
        
        # Check brick collisions
        for brick in self.bricks:
            if brick.is_destroyed():
                continue
                
            brick_bbox = brick.get_bounding_box()
            
            if check_brick_collision(
                *ball_bbox,
                *brick_bbox
            ):
                # Destroy brick
                if brick.destroy():
                    self.score.increment_bricks_destroyed()
                    self.score.update(brick.get_points())
                
                # Resolve collision
                new_dx, new_dy = resolve_ball_brick_collision(
                    *ball_bbox,
                    *brick_bbox,
                    self.ball.dx,
                    self.ball.dy
                )
                self.ball.dx = new_dx
                self.ball.dy = new_dy
                break  # Only handle one collision per frame
        
        # Wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Game over condition (ball falls below paddle)
        if self.ball.y > self.screen_height:
            self.running = False

    def _draw_ball(self, screen) -> None:
        """Draw the ball on the screen."""
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )

    def _draw_paddle(self, screen) -> None:
        """Draw the paddle on the screen."""
        pygame.draw.rect(
            screen,
            (0, 255, 0),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )

    def _draw_bricks(self, screen) -> None:
        """Draw all bricks on the screen."""
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )

    def _draw_score(self, screen) -> None:
        """Draw the current score on the screen."""
        score_text = self.font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))