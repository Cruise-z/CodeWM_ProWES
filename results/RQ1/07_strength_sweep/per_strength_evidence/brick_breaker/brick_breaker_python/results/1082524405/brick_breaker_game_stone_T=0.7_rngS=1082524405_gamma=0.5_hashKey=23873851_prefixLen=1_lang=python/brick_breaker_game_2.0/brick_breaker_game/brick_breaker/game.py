"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, and cleanup. It manages the game entities and their interactions.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, ball_paddle_collision, ball_brick_collision, paddle_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class handles the game lifecycle, including initialization,
    the main game loop, and cleanup. It manages all game entities
    and their interactions.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Ball = Ball(self.screen_width // 2, self.screen_height // 2)
        self.paddle: Paddle = Paddle(self.screen_width // 2 - 50, self.screen_height - 30)
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score: Score = Score()
        self.running: bool = True
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating game state, and rendering graphics.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move("left")
            if keys[pygame.K_RIGHT]:
                self.paddle.move("right")
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This includes moving the ball, checking collisions,
        and updating the score.
        """
        # Move the ball
        self.ball.move()
        
        # Check collisions with walls
        if self.ball.x <= 0 or self.ball.x >= self.screen_width:
            self.ball.bounce("horizontal")
        if self.ball.y <= 0:
            self.ball.bounce("vertical")
        
        # Check collision with paddle
        if ball_paddle_collision(self.ball, self.paddle):
            self.ball.bounce("vertical")
        
        # Check collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if ball_brick_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce("vertical")
                self.score.update(10)
                break  # Only process first collision per frame
        
        # Check if paddle hits walls
        if paddle_wall_collision(self.paddle, self.screen_width):
            # Prevent paddle from going outside screen
            bounds = self.paddle.get_bounds()
            if bounds[0] <= 0:
                self.paddle.x = 0
            elif bounds[0] + bounds[2] >= self.screen_width:
                self.paddle.x = self.screen_width - bounds[2]
        
        # Check if ball falls below screen
        if self.ball.y > self.screen_height:
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 3.0
            self.ball.speed_y = -3.0

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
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
                    self.screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()