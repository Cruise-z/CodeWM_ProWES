"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
and collision detection to create a complete gameplay experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score, and controls the main game loop.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            width: Width of the game window (default: 800)
            height: Height of the game window (default: 600)
        """
        self.width = width
        self.height = height
        self.screen = None
        self.clock = None
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(width // 2, height // 2, 5, 5)
        self.paddle = Paddle(width // 2 - 50, height - 50, 100, 20)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (width - (8 * (brick_width + brick_padding))) // 2
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)
        
        self.score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and runs the
        game until the user closes the window or exits.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.width, self.height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            self.clock.tick(60)
        
        pygame.quit()

    def _handle_events(self) -> None:
        """
        Handle pygame events such as quit and keyboard input.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """
        Update game state including ball movement, collision detection,
        and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x <= 0 or self.ball.x >= self.width:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(brick.points)
                break
                
        # Check if all bricks are destroyed
        if all(brick.destroyed for brick in self.bricks):
            # In a full implementation, this would trigger a win condition
            pass

    def _draw(self) -> None:
        """
        Draw all game entities to the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (int(self.paddle.x), int(self.paddle.y), 
             int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (int(brick.x), int(brick.y), 
                     int(brick.width), int(brick.height))
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()