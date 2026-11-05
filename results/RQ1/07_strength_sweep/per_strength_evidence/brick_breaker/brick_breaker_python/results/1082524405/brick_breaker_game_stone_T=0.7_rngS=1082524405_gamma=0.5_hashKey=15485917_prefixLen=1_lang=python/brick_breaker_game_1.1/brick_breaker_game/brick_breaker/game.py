"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating all game entities
and handling the overall game state.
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
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes game components,
    and handles the interaction between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
    
    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        Creates a grid of bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and runs the game loop
        until the game is exited.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would be controlled by input)
        self.paddle.move('none', self.screen_width)
        
        # Check collisions
        self._handle_collisions()
        
        # Check win/lose conditions
        if self.score.is_win():
            print("You Win!")
            self.running = False
        elif self.score.is_loss():
            print("Game Over!")
            self.running = False
    
    def _handle_collisions(self) -> None:
        """
        Handle all collision detection and responses.
        
        Checks for collisions between the ball and other game entities,
        and responds appropriately.
        """
        # Ball and walls collision
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Ball and paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            bounce_direction = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            self.ball.bounce(bounce_direction)
        
        # Ball and bricks collision
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                bounce_direction = handle_ball_brick_collision(self.ball.rect, brick.rect)
                self.ball.bounce(bounce_direction)
                brick.destroy()
                self.score.update(brick_destroyed=True)
                break
        
        # Ball missed (bottom of screen)
        if self.ball.y > self.screen_height:
            self.score.update(ball_missed=True)
    
    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the ball, paddle, bricks, and score information.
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
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()