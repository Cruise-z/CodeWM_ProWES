"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, initializing and managing
the game entities (ball, paddle, bricks) and their interactions.
"""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, initializes game entities,
    handles user input, and coordinates game logic.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen. Defaults to 800.
            screen_height (int): Height of the game screen. Defaults to 600.
        """
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball: Ball = self._create_ball()
        self.paddle: Paddle = self._create_paddle()
        self.bricks: List[Brick] = self._create_bricks()
        self.score: Score = Score()
        
        # Game state
        self.running: bool = False
        self.clock: Optional[pygame.time.Clock] = None
        self.screen: Optional[pygame.Surface] = None

    def _create_ball(self) -> Ball:
        """
        Create and return the game ball.
        
        Returns:
            Ball: An initialized Ball instance.
        """
        return Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )

    def _create_paddle(self) -> Paddle:
        """
        Create and return the game paddle.
        
        Returns:
            Paddle: An initialized Paddle instance.
        """
        return Paddle(
            x=(self.screen_width - 100) // 2,
            y=self.screen_height - 50
        )

    def _create_bricks(self) -> List[Brick]:
        """
        Create and return a grid of bricks.
        
        Returns:
            List[Brick]: A list of initialized Brick instances.
        """
        bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Starting position for the brick grid
        start_x = (self.screen_width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        return bricks

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, sets up the game window,
        and runs the main game loop until the game is exited.
        """
        # Initialize pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Set game state to running
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control the frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection,
        and updating the score.
        """
        # Move the ball
        self.ball.move()
        
        # Check for wall collisions
        self._handle_wall_collisions()
        
        # Check for paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check for brick collisions
        self._handle_brick_collisions()
        
        # Update score
        self.score.update(self.bricks)

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with the game boundaries.
        """
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Bottom wall collision (game over condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # In a real game, this would trigger a game over
            pass

    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between the ball and bricks.
        """
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                break  # Only handle one collision per frame for simplicity

    def _render(self) -> None:
        """
        Render the game state to the screen.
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
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()