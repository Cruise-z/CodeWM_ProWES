"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, initializes game entities,
    runs the main game loop, and handles game events.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            width: Screen width in pixels (default: 800)
            height: Screen height in pixels (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.width: int = width
        self.height: int = height
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Ball = Ball(width // 2, height // 2)
        self.paddle: Paddle = Paddle(width // 2 - 40, height - 30)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (width - (10 * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score: Score = Score()
        self.running: bool = True
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles game events, updates game state,
        and renders the game screen until the game ends.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Cap the frame rate
            self.clock.tick(60)

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This includes moving the ball, checking collisions,
        updating scores, and checking game end conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Check collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_collision(self.ball, brick) and brick.alive:
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                self.score.update(10)
                break  # Only handle first collision per frame
        
        # Check if ball fell below paddle
        if self.ball.y > self.height:
            # In a full implementation, this would reduce lives
            # For now, we'll just reset ball position
            self.ball.x = self.width // 2
            self.ball.y = self.height // 2
            self.ball.dx = 3.0
            self.ball.dy = -3.0
        
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.alive)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            print("Congratulations! You won!")
            self.running = False

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        This clears the screen, draws all game entities,
        and updates the display.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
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
            (255, 255, 255),
            (int(self.paddle.x), int(self.paddle.y), self.paddle.width, self.paddle.height)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (int(brick.x), int(brick.y), brick.width, brick.height)
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()