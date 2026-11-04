"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game state, initializes components, and runs
    the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks = self._create_bricks()
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> List[Brick]:
        """
        Create a grid of bricks for the game.
        
        Returns:
            List[Brick]: A list of brick objects arranged in a grid
        """
        bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Starting position for the brick grid
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        return bricks

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, game updates, and rendering
        until the game is exited.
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
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection,
        and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win/lose conditions
        if self.score.check_win_condition(self.bricks):
            print("You Win!")
            self.running = False
        elif self.score.check_loss_condition(self.bricks):
            print("Game Over!")
            self.running = False

    def _handle_collisions(self) -> None:
        """
        Handle all collision scenarios in the game.
        
        This method checks for collisions between the ball and other objects
        and applies appropriate responses.
        """
        # Handle wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Handle ball-paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle ball-brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                break  # Break to avoid potential issues with modified list during iteration

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method clears the screen and draws all visible game objects.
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