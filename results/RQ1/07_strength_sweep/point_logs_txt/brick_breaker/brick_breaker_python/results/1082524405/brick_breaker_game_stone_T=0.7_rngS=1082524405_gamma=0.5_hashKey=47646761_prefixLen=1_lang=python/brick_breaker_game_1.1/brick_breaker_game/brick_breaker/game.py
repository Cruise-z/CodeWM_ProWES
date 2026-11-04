"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete gaming experience.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, and handles
    the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """
        Create a grid of bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Start position for the first brick
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, sets up the display, and runs the
        game loop until the game is exited.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._render(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the ball, checking collisions, updating scores,
        and handling game over conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Check paddle collision
        if check_collision(self.ball, self.paddle):
            # Determine bounce direction based on where the ball hits the paddle
            collision_direction = get_collision_direction(self.ball, self.paddle)
            self.ball.bounce(collision_direction)
        
        # Check brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                # Determine bounce direction
                collision_direction = get_collision_direction(self.ball, brick)
                self.ball.bounce(collision_direction)
                
                # Destroy the brick
                brick.destroy()
                bricks_to_remove.append(brick)
                
                # Update score
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check if player has won
        if self.score.is_win(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            print("Congratulations! You won!")
            self.running = False
        
        # Check if player has lost
        if self.score.is_lose(self.ball.rect.bottom, self.screen_height):
            print("Game Over! You lost.")
            self.running = False

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game entities to the screen.
        
        Args:
            screen (pygame.Surface): The pygame surface to draw on.
        """
        # Draw the ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))