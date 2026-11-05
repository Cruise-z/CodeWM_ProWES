"""Orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        # Create game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks (simple grid layout)
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 80
        brick_height = 30
        brick_padding = 5
        start_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """Run the main game loop."""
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
            
            # Update game objects
            self.ball.move()
            
            # Check collisions
            self._handle_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                print("Congratulations! You won!")
                self.running = False
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            self._draw_game_objects()
            
            # Update display
            pygame.display.flip()
            self.clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def _handle_collisions(self) -> None:
        """Handle all collision detection and responses."""
        # Ball and paddle collision
        if check_collision(
            (self.ball.rect.x, self.ball.rect.y, self.ball.rect.width, self.ball.rect.height),
            (self.paddle.rect.x, self.paddle.rect.y, self.paddle.rect.width, self.paddle.rect.height)
        ):
            bounce_direction = handle_ball_paddle_collision(
                (self.ball.rect.x, self.ball.rect.y, self.ball.rect.width, self.ball.rect.height),
                (self.paddle.rect.x, self.paddle.rect.y, self.paddle.rect.width, self.paddle.rect.height)
            )
            self.ball.bounce(bounce_direction)
        
        # Ball and brick collisions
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
                break  # Only process first collision per frame to avoid complex physics
        
        # Ball and wall collisions (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Ball and top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Ball falls below paddle (lose condition)
        if self.ball.y - self.ball.radius > self.screen_height:
            print("Game Over! Ball fell below paddle.")
            self.running = False

    def _draw_game_objects(self) -> None:
        """Draw all game objects on the screen."""
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),  # White color
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),  # Green color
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