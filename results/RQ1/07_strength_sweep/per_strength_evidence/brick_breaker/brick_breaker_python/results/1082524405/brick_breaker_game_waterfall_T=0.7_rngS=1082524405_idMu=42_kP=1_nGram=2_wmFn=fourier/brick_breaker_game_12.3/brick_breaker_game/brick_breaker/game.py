"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = None
        self.paddle = None
        self.bricks = []
        self.score = None
        self.lives = 3
        self.running = False
        self.initialize_game()

    def initialize_game(self) -> None:
        """Initialize game components."""
        # Initialize ball
        self.ball = Ball(
            position=(self.screen_width // 2, self.screen_height // 2),
            velocity=(3, -3),
            radius=10
        )
        
        # Initialize paddle
        self.paddle = Paddle(
            position=(self.screen_width // 2 - 50, self.screen_height - 50),
            width=100,
            height=15,
            color=(255, 255, 255),
            speed=5
        )
        
        # Initialize bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(
                    position=(x, y),
                    width=brick_width,
                    height=brick_height,
                    color=(255, 0, 0),
                    points=10
                )
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score(0)

    def update(self) -> bool:
        """Update game state for one frame.
        
        Returns:
            True if the game should continue, False if game over.
        """
        if not self.running:
            return False
            
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Handle paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        bricks_destroyed = 0
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update(brick.points)
                bricks_destroyed += 1
        
        # Check win condition
        if self.score.is_winner(bricks_destroyed, len(self.bricks)):
            return False
        
        # Check lose condition
        if self.ball.get_rect().bottom >= self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                return False
            # Reset ball position
            self.ball = Ball(
                position=(self.screen_width // 2, self.screen_height // 2),
                velocity=(3, -3),
                radius=10
            )
        
        return True

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            A string describing the result of the game.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            self.paddle.move(direction)
            
            # Ensure paddle stays within screen bounds
            self.paddle.set_bounds(0, self.screen_width)
            
            # Update game state
            self.running = self.update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Black background
            
            # Draw ball
            pygame.draw.circle(
                screen,
                self.ball.color,
                (int(self.ball.position[0]), int(self.ball.position[1])),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                self.paddle.color,
                self.paddle.get_rect()
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(
                        screen,
                        brick.color,
                        brick.get_rect()
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            screen.blit(lives_text, (10, 50))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()
        
        if self.score.is_winner(len([b for b in self.bricks if b.is_destroyed()]), len(self.bricks)):
            return "You Win!"
        elif self.lives <= 0:
            return "Game Over!"
        else:
            return "Game Exited"