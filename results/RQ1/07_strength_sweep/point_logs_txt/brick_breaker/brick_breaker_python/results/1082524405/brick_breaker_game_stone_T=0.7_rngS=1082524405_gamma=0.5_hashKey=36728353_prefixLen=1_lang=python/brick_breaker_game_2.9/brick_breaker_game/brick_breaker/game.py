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
            
            # Handle wall collisions
            ball_pos = self.ball.get_position()
            ball_bbox = self.ball.get_bounding_box()
            
            # Left and right walls
            if ball_pos[0] - self.ball.radius <= 0 or ball_pos[0] + self.ball.radius >= self.screen_width:
                self.ball.bounce(horizontal=True)
            
            # Top wall
            if ball_pos[1] - self.ball.radius <= 0:
                self.ball.bounce(vertical=True)
            
            # Bottom wall - game over condition
            if ball_pos[1] + self.ball.radius >= self.screen_height:
                self.running = False
            
            # Check paddle collision
            paddle_bbox = self.paddle.get_bounding_box()
            if check_paddle_collision(
                ball_bbox[0], ball_bbox[1], ball_bbox[2], ball_bbox[3],
                paddle_bbox[0], paddle_bbox[1], paddle_bbox[2], paddle_bbox[3]
            ):
                # Resolve collision
                ball_dx, ball_dy = resolve_ball_paddle_collision(
                    ball_bbox[0], ball_bbox[1], ball_bbox[2], ball_bbox[3],
                    paddle_bbox[0], paddle_bbox[1], paddle_bbox[2], paddle_bbox[3],
                    self.ball.dx, self.ball.dy
                )
                self.ball.dx = ball_dx
                self.ball.dy = ball_dy
            
            # Check brick collisions
            for brick in self.bricks:
                if not brick.is_destroyed():
                    brick_bbox = brick.get_bounding_box()
                    if check_brick_collision(
                        ball_bbox[0], ball_bbox[1], ball_bbox[2], ball_bbox[3],
                        brick_bbox[0], brick_bbox[1], brick_bbox[2], brick_bbox[3]
                    ):
                        # Destroy brick
                        if brick.destroy():
                            self.score.increment_bricks_destroyed()
                            self.score.update(brick.get_points())
                            
                            # Resolve collision
                            ball_dx, ball_dy = resolve_ball_brick_collision(
                                ball_bbox[0], ball_bbox[1], ball_bbox[2], ball_bbox[3],
                                brick_bbox[0], brick_bbox[1], brick_bbox[2], brick_bbox[3],
                                self.ball.dx, self.ball.dy
                            )
                            self.ball.dx = ball_dx
                            self.ball.dy = ball_dy
            
            # Check for win condition
            if self.score.is_winner():
                self.running = False
            
            # Draw everything
            screen.fill((0, 0, 0))
            
            # Draw ball
            pygame.draw.circle(
                screen,
                (255, 255, 255),
                (int(ball_pos[0]), int(ball_pos[1])),
                int(self.ball.radius)
            )
            
            # Draw paddle
            paddle_pos = self.paddle.get_position()
            pygame.draw.rect(
                screen,
                (0, 255, 0),
                (
                    int(paddle_pos[0]),
                    int(paddle_pos[1]),
                    int(self.paddle.width),
                    int(self.paddle.height)
                )
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    brick_pos = brick.get_position()
                    pygame.draw.rect(
                        screen,
                        (255, 0, 0),
                        (
                            int(brick_pos[0]),
                            int(brick_pos[1]),
                            int(brick.width),
                            int(brick.height)
                        )
                    )
            
            # Draw score
            score_text = self.font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw bricks remaining
            bricks_text = self.font.render(f"Bricks: {len(self.bricks) - self.score._bricks_destroyed}", True, (255, 255, 255))
            screen.blit(bricks_text, (10, 50))
            
            pygame.display.flip()
            self.clock.tick(60)
        
        pygame.quit()
        return "Game completed successfully"