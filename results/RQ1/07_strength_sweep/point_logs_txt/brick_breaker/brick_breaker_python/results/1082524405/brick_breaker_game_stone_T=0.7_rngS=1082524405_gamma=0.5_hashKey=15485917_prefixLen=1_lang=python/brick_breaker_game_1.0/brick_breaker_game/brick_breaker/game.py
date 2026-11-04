"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's lifecycle, including initialization,
main game loop, and cleanup operations.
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
    
    This class manages the game state, coordinates between different
    game entities, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (int): Width of the game screen in pixels.
            screen_height (int): Height of the game screen in pixels.
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Ball = self._create_ball()
        self.paddle: Paddle = self._create_paddle()
        self.bricks: List[Brick] = self._create_bricks()
        self.score: Score = Score()
        
        # Game state
        self.running: bool = True
        self.clock = pygame.time.Clock()

    def _create_ball(self) -> Ball:
        """
        Create and return a new Ball instance.
        
        Returns:
            Ball: A newly created Ball instance.
        """
        return Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0,
            color=(255, 255, 255)
        )

    def _create_paddle(self) -> Paddle:
        """
        Create and return a new Paddle instance.
        
        Returns:
            Paddle: A newly created Paddle instance.
        """
        return Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
            width=100,
            height=15,
            speed=8.0,
            color=(255, 255, 255)
        )

    def _create_bricks(self) -> List[Brick]:
        """
        Create and return a list of Brick instances.
        
        Returns:
            List[Brick]: A list of newly created Brick instances.
        """
        bricks = []
        brick_width = 75
        brick_height = 20
        brick_rows = 5
        brick_cols = 10
        padding = 5
        offset_x = (self.screen_width - (brick_cols * (brick_width + padding))) // 2
        offset_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = offset_x + col * (brick_width + padding) + brick_width // 2
                y = offset_y + row * (brick_height + padding) + brick_height // 2
                color = colors[row % len(colors)]
                brick = Brick(x, y, brick_width, brick_height, color, 10)
                bricks.append(brick)
                
        return bricks

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop, event processing, updating game state,
        and rendering the game screen.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle ball collisions
            self._handle_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win/lose conditions
            if self.score.check_win_condition(self.bricks):
                print("Congratulations! You won!")
                self.running = False
            elif self._check_loss_condition():
                print("Game Over! You lost.")
                self.running = False
                
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and other game entities
        and applies appropriate responses.
        """
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process first collision to avoid multiple hits
                
        # Ball and wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
        if self.ball.rect.bottom >= self.screen_height:
            # Ball went below screen - lose condition
            pass

    def _check_loss_condition(self) -> bool:
        """
        Check if the player has lost the game.
        
        Returns:
            bool: True if the game is lost, False otherwise.
        """
        # Loss condition: ball falls below the screen
        return self.ball.rect.bottom >= self.screen_height

    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method clears the screen and redraws all game entities.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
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
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()