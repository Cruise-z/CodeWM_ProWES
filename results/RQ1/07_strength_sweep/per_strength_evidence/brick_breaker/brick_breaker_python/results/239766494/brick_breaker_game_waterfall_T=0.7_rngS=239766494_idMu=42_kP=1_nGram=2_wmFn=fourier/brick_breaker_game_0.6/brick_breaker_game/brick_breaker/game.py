"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_brick_collision,
    handle_wall_collision,
    handle_paddle_collision,
    handle_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle, managing entities and game rules."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            dx=5.0,
            dy=-5.0
        )
        self.paddle: Paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50,
            width=100,
            height=20
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score: Score = Score()
        
        # Game state
        self.running: bool = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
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
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """Run the main game loop."""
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
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Move the ball
            self.ball.move()
            
            # Handle collisions
            handle_wall_collision(self.ball, self.screen_width, self.screen_height)
            
            # Check collision with paddle
            handle_paddle_collision(self.ball, self.paddle)
            
            # Check collision with bricks
            for brick in self.bricks:
                handle_brick_collision(self.ball, brick)
            
            # Update score based on destroyed bricks
            destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed)
            self.score.update(destroyed_bricks)
            
            # Check win condition
            if self.score.is_win(destroyed_bricks, len(self.bricks)):
                print("You Win!")
                self.running = False
            
            # Check loss condition
            if self.score.is_loss(self.ball.y, self.screen_height):
                print("Game Over!")
                self.running = False
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                (255, 255, 255),
                pygame.Rect(
                    int(self.paddle.x),
                    int(self.paddle.y),
                    int(self.paddle.width),
                    int(self.paddle.height)
                )
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(
                        screen,
                        (255, 0, 0),
                        pygame.Rect(
                            int(brick.x),
                            int(brick.y),
                            int(brick.width),
                            int(brick.height)
                        )
                    )
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()