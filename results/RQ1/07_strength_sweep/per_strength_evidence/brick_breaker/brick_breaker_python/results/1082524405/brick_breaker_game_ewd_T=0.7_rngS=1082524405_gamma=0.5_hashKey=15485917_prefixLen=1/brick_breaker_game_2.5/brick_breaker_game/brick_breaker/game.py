"""
Game orchestration for the brick breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, and cleanup.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision, handle_wall_collision
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        
        # Initialize game objects
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            dx=5.0,
            dy=-5.0
        )
        
        self.paddle: Paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 40,
            width=100,
            height=20
        )
        
        self.bricks: List[Brick] = self._create_bricks()
        self.score: Score = Score()
        
        # Game state
        self.running: bool = False

    def _create_bricks(self) -> List[Brick]:
        """
        Create a grid of bricks for the game.

        Returns:
            A list of Brick instances arranged in a grid pattern.
        """
        bricks: List[Brick] = []
        brick_width: int = 75
        brick_height: int = 20
        brick_padding: int = 5
        rows: int = 5
        cols: int = 10
        
        for row in range(rows):
            for col in range(cols):
                x: int = col * (brick_width + brick_padding) + brick_padding
                y: int = row * (brick_height + brick_padding) + brick_padding + 50
                bricks.append(Brick(x, y, brick_width, brick_height))
        
        return bricks

    def run(self) -> None:
        """
        Run the main game loop.
        """
        pygame.init()
        screen: pygame.Surface = pygame.display.set_mode(
            (self.screen_width, self.screen_height)
        )
        pygame.display.set_caption("Brick Breaker")
        clock: pygame.time.Clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._render(screen)
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check collisions with bricks
        bricks_to_destroy: List[Brick] = []
        for brick in self.bricks:
            if check_brick_collision(self.ball, brick):
                bricks_to_destroy.append(brick)
                self.ball.bounce(vertical=True)
                break  # Only handle one collision per frame
        
        # Destroy collided bricks and update score
        for brick in bricks_to_destroy:
            brick.destroy()
            self.score.update(10)
        
        # Check win condition
        bricks_destroyed: int = sum(1 for brick in self.bricks if not brick.alive)
        if self.score.is_winner(bricks_destroyed, len(self.bricks)):
            print("You win!")
            self.running = False
        
        # Check game over condition
        if self.score.is_game_over(self.ball.y, self.screen_height):
            print("Game Over!")
            self.running = False

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game objects to the screen.

        Args:
            screen: The pygame surface to draw on.
        """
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
            (0, 255, 0),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Draw score
        font: pygame.font.Font = pygame.font.SysFont(None, 36)
        score_text: pygame.Surface = font.render(
            f"Score: {self.score.value}",
            True,
            (255, 255, 255)
        )
        screen.blit(score_text, (10, 10))