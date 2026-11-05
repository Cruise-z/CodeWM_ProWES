"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_ball_brick_collision,
    handle_ball_paddle_collision,
    handle_ball_wall_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle including entities and rules."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            dx=5,
            dy=-5
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 30,
            width=100
        )
        
        # Create bricks
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_rows = 5
        brick_cols = 10
        brick_padding = 5
        brick_offset_top = 60
        brick_offset_left = 30
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                brick_x = brick_offset_left + col * (brick_width + brick_padding)
                brick_y = brick_offset_top + row * (brick_height + brick_padding)
                self.bricks.append(Brick(brick_x, brick_y, brick_width, brick_height))
        
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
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
                self.paddle.move_left()
            if keys[pygame.K_RIGHT]:
                self.paddle.move_right()
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            # Ball-wall collisions
            handle_ball_wall_collision(self.ball, self.screen_width, self.screen_height)
            
            # Ball-paddle collisions
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball-brick collisions
            for brick in self.bricks[:]:  # Iterate over a copy to allow removal
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(10)
                    # Remove destroyed brick from list
                    self.bricks.remove(brick)
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(
                        self.screen,
                        (255, 0, 0),
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()