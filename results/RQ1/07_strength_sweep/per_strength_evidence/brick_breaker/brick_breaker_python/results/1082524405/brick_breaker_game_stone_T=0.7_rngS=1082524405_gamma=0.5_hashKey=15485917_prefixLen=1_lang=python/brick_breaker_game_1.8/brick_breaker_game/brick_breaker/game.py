"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating all game entities
and handling game state transitions.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision, handle_paddle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes game objects,
    handles user input, and updates game state.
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
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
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
        brick_rows = 5
        brick_cols = 10
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                bricks.append(Brick(x, y, brick_width, brick_height, color))
                
        return bricks

    def handle_input(self) -> None:
        """
        Handle keyboard input for paddle movement.
        """
        keys = pygame.key.get_pressed()
        direction = 0
        
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            direction = -1
        elif keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            direction = 1
            
        self.paddle.move(direction)
        self.paddle.keep_in_bounds(self.screen_width)

    def update(self) -> None:
        """
        Update game state for one frame.
        
        This includes moving objects, checking collisions,
        updating scores, and checking win/loss conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True, vertical=False)
        if self.ball.rect.top <= 0:
            self.ball.bounce(horizontal=False, vertical=True)
            
        # Check if ball went below the screen (lose condition)
        if self.ball.rect.bottom >= self.screen_height:
            # In a real game, this would trigger a loss
            pass
            
        # Check paddle collision
        if check_collision(self.ball, self.paddle):
            handle_paddle_collision(self.ball, self.paddle)
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                break
                
        # Update score
        self.score.update(self.bricks)
        
        # Keep ball in bounds horizontally
        if self.ball.rect.left < 0:
            self.ball.rect.left = 0
            self.ball.x = self.ball.rect.centerx
        elif self.ball.rect.right > self.screen_width:
            self.ball.rect.right = self.screen_width
            self.ball.x = self.ball.rect.centerx
            
        # Keep ball in bounds vertically
        if self.ball.rect.top < 0:
            self.ball.rect.top = 0
            self.ball.y = self.ball.rect.centery

    def draw(self) -> None:
        """
        Draw all game objects to the screen.
        """
        if not self.screen:
            return
            
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose messages
        if self.score.is_win(self.bricks):
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
            
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and runs the game
        until the user closes the window or wins/loses.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control game speed
            self.clock.tick(60)
            
            # Check win condition
            if self.score.is_win(self.bricks):
                # Wait a bit before ending
                pygame.time.delay(2000)
                self.running = False
                
        pygame.quit()