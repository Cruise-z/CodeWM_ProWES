"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete gaming experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    ball_paddle_collision,
    ball_wall_collision,
    ball_brick_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen. Defaults to 800.0.
            screen_height (float): Height of the game screen. Defaults to 600.0.
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((int(screen_width), int(screen_height)))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 50, screen_height - 30)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = (screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                points = 10 if row < 2 else 20 if row < 4 else 30
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.running = True
        self.clock = pygame.time.Clock()
        
        # Font for displaying text
        self.font = pygame.font.Font(None, 36)

    def handle_events(self) -> None:
        """
        Handle pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update(self) -> None:
        """
        Update game state including ball movement, collision detection,
        and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        collisions = ball_wall_collision(
            self.ball.x, 
            self.ball.y, 
            self.ball.radius,
            self.screen_width,
            self.screen_height
        )
        
        # Handle wall collisions
        if 'left' in collisions or 'right' in collisions:
            self.ball.bounce('horizontal')
        if 'top' in collisions:
            self.ball.bounce('vertical')
        if 'bottom' in collisions:
            # Player loses a life
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.screen_width / 2
                self.ball.y = self.screen_height / 2
                self.ball.angle = 45.0
                self.ball.angle_rad = 45.0
                self.ball.velocity_x = self.ball.speed * pygame.math.Vector2(1, 0).x
                self.ball.velocity_y = self.ball.speed * pygame.math.Vector2(1, 0).y
        
        # Check paddle collision
        if ball_paddle_collision(
            self.ball.x,
            self.ball.y,
            self.ball.radius,
            self.paddle.x,
            self.paddle.y,
            self.paddle.width,
            self.paddle.height
        ):
            self.ball.bounce('vertical')
        
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed and ball_brick_collision(
                self.ball.x,
                self.ball.y,
                self.ball.radius,
                brick.x,
                brick.y,
                brick.width,
                brick.height
            ):
                brick.destroy()
                self.score.update(brick.points)
                self.ball.bounce('vertical')
                break  # Only handle one collision per frame for simplicity
        
        # Move the paddle based on user input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            self.running = False

    def draw(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
        
        # Draw score and lives
        score_text = self.font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        lives_text = self.font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop until the game ends.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(60)  # 60 FPS
            
        # Display game over or win message
        self.screen.fill((0, 0, 0))
        if self.score.is_win(len(self.bricks)):
            message = "You Win!"
        else:
            message = "Game Over"
            
        text = self.font.render(message, True, (255, 255, 255))
        text_rect = text.get_rect(center=(self.screen_width/2, self.screen_height/2))
        self.screen.blit(text, text_rect)
        
        pygame.display.flip()
        
        # Wait a bit before quitting
        pygame.time.wait(2000)
        
        # Quit pygame
        pygame.quit()