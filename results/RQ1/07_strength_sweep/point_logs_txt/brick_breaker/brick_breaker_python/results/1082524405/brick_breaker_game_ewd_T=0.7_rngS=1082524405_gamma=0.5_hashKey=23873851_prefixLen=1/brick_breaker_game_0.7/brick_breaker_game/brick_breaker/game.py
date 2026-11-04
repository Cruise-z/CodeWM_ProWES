"""
Game lifecycle orchestration for the Brick Breaker game.

This module contains the main Game class that orchestrates the game's
lifecycle, including initialization, game loop execution, and cleanup.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    collision detection, and scoring system.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.running = False
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the game loop until
        the game is exited or the player wins/loses.
        """
        self.running = True
        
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
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the ball, checking collisions, updating scores,
        and checking win/lose conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Check collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Check collision with paddle
        bounce_direction = handle_ball_paddle_collision(self.ball, self.paddle)
        if bounce_direction:
            self.ball.bounce(bounce_direction)
        
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                bounce_direction = handle_ball_brick_collision(self.ball, brick)
                if bounce_direction:
                    self.ball.bounce(bounce_direction)
                    brick.destroy()
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.has_won(len(self.bricks)):
            print("Congratulations! You won!")
            self.running = False
        
        # Check lose condition
        if self.score.has_lost(self.ball.y, self.screen_height):
            print("Game Over! You lost.")
            self.running = False

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method clears the screen and draws all game entities.
        """
        # Fill screen with black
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
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()