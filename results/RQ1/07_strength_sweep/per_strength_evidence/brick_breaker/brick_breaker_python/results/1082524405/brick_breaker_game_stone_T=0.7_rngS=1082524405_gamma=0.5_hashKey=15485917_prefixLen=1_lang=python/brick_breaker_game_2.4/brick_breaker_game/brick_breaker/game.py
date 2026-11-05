"""
Game lifecycle orchestration for the brick breaker game.

This module coordinates the game's lifecycle, including initialization,
main game loop, and cleanup. It manages the interactions between game
entities and applies game rules.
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
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It handles the main game loop and applies game rules.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize the game with default dimensions.
        
        Args:
            width: Width of the game window
            height: Height of the game window
        """
        self.width: int = width
        self.height: int = height
        self.screen: pygame.Surface = pygame.display.set_mode((width, height))
        self.clock: pygame.time.Clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball: Ball = Ball(width // 2, height // 2, 5.0, -5.0)
        self.paddle: Paddle = Paddle(width // 2 - 50, height - 50, 100, 20)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score: Score = Score()
        
        # Game state
        self.running: bool = False

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs the main event loop,
        handling input, updating game state, and rendering the display.
        """
        pygame.init()
        pygame.display.set_caption("Brick Breaker")
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._render()
            self.clock.tick(60)  # 60 FPS
            
        pygame.quit()

    def _handle_events(self) -> None:
        """Handle pygame events including quit and keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        # Handle continuous key presses for paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-self.paddle.speed)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(self.paddle.speed)

    def _update(self) -> None:
        """Update game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        self._check_wall_collisions()
        
        # Check for collision with paddle
        if check_collision(self.ball, self.paddle):
            # Bounce the ball vertically when hitting the paddle
            self.ball.bounce(vertical=True)
            
        # Check for collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy of the list
            if check_collision(self.ball, brick) and brick.alive:
                brick.destroy()
                self.score.update(1)
                # Bounce the ball in both directions when hitting a brick
                self.ball.bounce(horizontal=True, vertical=True)
                
        # Check if ball went below the paddle (lose condition)
        if self.ball.y > self.height:
            # Reset ball position for simplicity
            self.ball.x = self.width // 2
            self.ball.y = self.height // 2
            self.ball.dx = 5.0
            self.ball.dy = -5.0

    def _check_wall_collisions(self) -> None:
        """Check and handle collisions with game boundaries."""
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)

    def _render(self) -> None:
        """Render the game state to the screen."""
        self.screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          int(self.ball.radius))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), 
                        (int(self.paddle.x), int(self.paddle.y), 
                         int(self.paddle.width), int(self.paddle.height)))
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(self.screen, (255, 0, 0), 
                               (int(brick.x), int(brick.y), 
                                int(brick.width), int(brick.height)))
        
        # Draw score
        font = pygame.font.SysFont(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        pygame.display.flip()