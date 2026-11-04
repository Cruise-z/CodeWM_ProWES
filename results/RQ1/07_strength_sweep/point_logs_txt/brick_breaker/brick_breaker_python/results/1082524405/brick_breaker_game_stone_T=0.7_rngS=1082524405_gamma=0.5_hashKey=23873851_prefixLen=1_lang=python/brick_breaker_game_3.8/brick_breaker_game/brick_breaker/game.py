"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10.0,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 40,
            width=100.0,
            height=20.0,
            speed=8.0
        )
        
        # Create bricks (simple grid layout)
        self.bricks: List[Brick] = []
        brick_width = 80.0
        brick_height = 30.0
        brick_padding = 5.0
        start_x = brick_padding
        start_y = 50.0
        
        # Create 10 rows of bricks
        for row in range(10):
            for col in range(8):
                brick_x = start_x + col * (brick_width + brick_padding)
                brick_y = start_y + row * (brick_height + brick_padding)
                brick = Brick(
                    x=brick_x,
                    y=brick_y,
                    width=brick_width,
                    height=brick_height,
                    color=(255, 0, 0)  # Red bricks
                )
                self.bricks.append(brick)
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Cap the frame rate
            self.clock.tick(60)
        
        pygame.quit()

    def update(self) -> None:
        """Update game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Check collisions
        # Ball with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Ball with paddle
        if check_collision(
            (self.ball.rect.x, self.ball.rect.y, self.ball.rect.width, self.ball.rect.height),
            (self.paddle.rect.x, self.paddle.rect.y, self.paddle.rect.width, self.paddle.rect.height)
        ):
            bounce_direction = handle_ball_paddle_collision(
                (self.ball.rect.x, self.ball.rect.y, self.ball.rect.width, self.ball.rect.height),
                (self.paddle.rect.x, self.paddle.rect.y, self.paddle.rect.width, self.paddle.rect.height)
            )
            self.ball.bounce(bounce_direction)
        
        # Ball with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(
                (self.ball.rect.x, self.ball.rect.y, self.ball.rect.width, self.ball.rect.height),
                (brick.rect.x, brick.rect.y, brick.rect.width, brick.rect.height)
            ):
                brick.destroy()
                bounce_direction = handle_ball_brick_collision(
                    (self.ball.rect.x, self.ball.rect.y, self.ball.rect.width, self.ball.rect.height),
                    (brick.rect.x, brick.rect.y, brick.rect.width, brick.rect.height)
                )
                self.ball.bounce(bounce_direction)
                break  # Only process first collision per frame
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            print("Congratulations! You've cleared all bricks!")
            self.running = False

    def render(self) -> None:
        """Render all game elements to the screen."""
        # Fill background
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw paddle
        pygame.draw.rect(self.screen, (0, 255, 0), self.paddle.rect)  # Green paddle
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), int(self.ball.radius))
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()