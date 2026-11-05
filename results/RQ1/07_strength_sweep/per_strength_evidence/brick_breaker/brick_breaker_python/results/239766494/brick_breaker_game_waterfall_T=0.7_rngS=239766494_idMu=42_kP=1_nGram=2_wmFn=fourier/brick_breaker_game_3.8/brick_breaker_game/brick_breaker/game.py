"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_ball_brick_collision,
    handle_ball_paddle_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, update, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800).
            screen_height: Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(
            position=(screen_width // 2, screen_height // 2),
            velocity=(4, -4),
            radius=10
        )
        
        self.paddle = Paddle(
            position=(screen_width // 2 - 40, screen_height - 30),
            width=80,
            height=10
        )
        
        self.bricks: List[Brick] = []
        self._initialize_bricks()
        
        self.score = Score()
        
        # Game state
        self.running = False

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(
                    position=(x, y),
                    width=brick_width,
                    height=brick_height
                )
                self.bricks.append(brick)

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run.
        """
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
            
            # Handle paddle input
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle collisions
            # Wall collisions
            handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
            
            # Paddle collision
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Brick collisions
            for brick in self.bricks:
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(10)
            
            # Check win condition
            destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
            if self.score.is_win(destroyed_bricks, len(self.bricks)):
                self.running = False
                return "You Win!"
            
            # Check loss condition
            if self.score.is_loss(self.ball.position[1], self.screen_height):
                self.running = False
                return "Game Over"
            
            # Render everything
            screen.fill((0, 0, 0))
            
            # Draw ball
            pygame.draw.circle(
                screen,
                (255, 255, 255),
                (int(self.ball.position[0]), int(self.ball.position[1])),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                (255, 255, 255),
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()
        return "Game completed"

    def get_game_state(self) -> dict:
        """Get the current game state.
        
        Returns:
            dict: Dictionary containing game state information.
        """
        return {
            "ball_position": self.ball.position,
            "ball_velocity": self.ball.velocity,
            "paddle_position": self.paddle.position,
            "bricks_destroyed": sum(1 for brick in self.bricks if brick.destroyed),
            "total_bricks": len(self.bricks),
            "score": self.score.value
        }