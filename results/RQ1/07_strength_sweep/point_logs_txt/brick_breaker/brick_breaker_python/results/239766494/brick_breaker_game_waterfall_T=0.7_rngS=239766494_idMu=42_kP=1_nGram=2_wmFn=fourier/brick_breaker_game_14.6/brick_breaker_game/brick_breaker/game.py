"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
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
        
        # Initialize Pygame
        pygame.init()
        
        # Create game objects
        self.ball = Ball((screen_width // 2, screen_height // 2), (4, -4))
        self.paddle = Paddle((screen_width // 2 - 40, screen_height - 30))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up the screen
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Set up the clock
        self.clock = pygame.time.Clock()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set paddle bounds
        self.paddle.set_bounds(0, screen_width)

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
                self.bricks.append(Brick((x, y)))

    def update(self) -> bool:
        """Update the game state.
        
        Returns:
            bool: True if the game should continue, False if game over.
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                return False
        
        # Get keys pressed
        keys = pygame.key.get_pressed()
        
        # Move paddle
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
        
        # Move paddle bounds
        self.paddle.set_bounds(0, self.screen_width)
        
        # Move ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.position[0] <= self.ball.radius or self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
        
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.position[1] > self.screen_height:
            # For simplicity, we'll just end the game here when ball goes out
            return False
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                bricks_to_remove.append(brick)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check win condition
        if len([b for b in self.bricks if not b.destroyed]) == 0:
            return False
        
        return True

    def render(self) -> None:
        """Render the game state."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.position[0]), int(self.ball.position[1])),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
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
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result message of the game.
        """
        running = True
        while running:
            running = self.update()
            self.render()
            self.clock.tick(60)
        
        # Return appropriate message
        if len([b for b in self.bricks if not b.destroyed]) == 0:
            return "You Win!"
        else:
            return "Game Over"