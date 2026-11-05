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
        """Initialize the game with screen dimensions and create game entities.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height - 50)
        self.paddle = Paddle(screen_width // 2, screen_height - 20)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create bricks
        self._create_bricks()
        
        # Set paddle bounds
        self.paddle.set_bounds(0, screen_width)

    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Different point values for different rows
                points = 10 + (rows - row - 1) * 5
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Get ball bounding box
        ball_left, ball_top, ball_right, ball_bottom = self.ball.get_bounding_box()
        
        # Check collision with paddle
        paddle_left, paddle_top, paddle_right, paddle_bottom = self.paddle.get_bounding_box()
        if check_paddle_collision(
            ball_left, ball_top, ball_right, ball_bottom,
            paddle_left, paddle_top, paddle_right, paddle_bottom
        ):
            # Resolve paddle collision
            new_dx, new_dy = resolve_ball_paddle_collision(
                ball_left, ball_top, ball_right, ball_bottom,
                paddle_left, paddle_top, paddle_right, paddle_bottom,
                self.ball.dx, self.ball.dy
            )
            self.ball.dx = new_dx
            self.ball.dy = new_dy
        
        # Check collision with bricks
        for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
            if not brick.is_visible():
                continue
                
            brick_left, brick_top, brick_right, brick_bottom = brick.get_bounding_box()
            if check_brick_collision(
                ball_left, ball_top, ball_right, ball_bottom,
                brick_left, brick_top, brick_right, brick_bottom
            ):
                # Resolve brick collision
                new_dx, new_dy = resolve_ball_brick_collision(
                    ball_left, ball_top, ball_right, ball_bottom,
                    brick_left, brick_top, brick_right, brick_bottom,
                    self.ball.dx, self.ball.dy
                )
                self.ball.dx = new_dx
                self.ball.dy = new_dy
                
                # Update score and destroy brick
                points = brick.destroy()
                self.score.update(points)
                
                # Break out of the loop since only one collision is processed per frame
                break
        
        # Check if ball hits the top, left, or right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Check if ball hits the bottom (game over condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.score.set_game_over()

    def _check_win_condition(self) -> None:
        """Check if the player has won the game."""
        # Player wins if all bricks are destroyed
        if all(not brick.is_visible() for brick in self.bricks):
            self.score.set_win()

    def run(self) -> None:
        """Run the main game loop."""
        # Initialize pygame
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            self.paddle.move(direction)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check win condition
            self._check_win_condition()
            
            # Check if game is over
            if self.score.is_game_over() or self.score.is_win():
                running = False
            
            # Drawing
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                int(self.ball.radius)
            )
            
            # Draw paddle
            paddle_rect = pygame.Rect(
                int(self.paddle.x - self.paddle.width / 2),
                int(self.paddle.y - self.paddle.height / 2),
                int(self.paddle.width),
                int(self.paddle.height)
            )
            pygame.draw.rect(screen, (0, 255, 0), paddle_rect)
            
            # Draw bricks
            for brick in self.bricks:
                if brick.is_visible():
                    brick_rect = pygame.Rect(
                        int(brick.x - brick.width / 2),
                        int(brick.y - brick.height / 2),
                        int(brick.width),
                        int(brick.height)
                    )
                    pygame.draw.rect(screen, (255, 0, 0), brick_rect)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()