"""
Game orchestration module for the Brick Breaker game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, and handling game states.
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
    Main game class that orchestrates all game components.
    
    This class handles the game loop, updates game state, and manages
    interactions between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the Game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)
        
        self.score = Score()
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game until
        the window is closed or the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        self.game_over = False
        self.win = False
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            if not self.game_over and not self.win:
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
        Update game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a simple AI for demo purposes)
        # In a real implementation, this would respond to user input
        if self.ball.x < self.paddle.x:
            self.paddle.move('left', self.screen_width)
        else:
            self.paddle.move('right', self.screen_width)
        
        # Wall collisions (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Bottom wall collision (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.game_over = True
        
        # Paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            bounce_direction = handle_ball_collision(self.ball.rect, self.paddle.rect, 'paddle')
            self.ball.bounce(bounce_direction)
        
        # Brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.score.update(10)
                bounce_direction = handle_ball_collision(self.ball.rect, brick.rect, 'brick')
                self.ball.bounce(bounce_direction)
                break  # Only handle one collision per frame for simplicity
        
        # Check win condition
        if all(brick.destroyed for brick in self.bricks):
            self.win = True

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game elements to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Draw the ball
        pygame.draw.circle(
            screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            screen,
            (0, 255, 0),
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
        
        # Draw game over or win messages
        if self.game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 0, 0))
            screen.blit(game_over_text, (self.screen_width//2 - 150, self.screen_height//2))
        
        if self.win:
            font = pygame.font.Font(None, 72)
            win_text = font.render("YOU WIN!", True, (0, 255, 0))
            screen.blit(win_text, (self.screen_width//2 - 120, self.screen_height//2))