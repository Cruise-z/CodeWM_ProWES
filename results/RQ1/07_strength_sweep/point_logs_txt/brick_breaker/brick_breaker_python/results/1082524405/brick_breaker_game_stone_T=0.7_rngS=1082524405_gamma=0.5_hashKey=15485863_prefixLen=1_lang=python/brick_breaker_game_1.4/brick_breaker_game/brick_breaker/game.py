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
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision, handle_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes all game components,
    and handles the coordination between entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
        
        # Set total bricks for win condition
        self.score.set_total_bricks(len(self.bricks))
        
    def _create_bricks(self) -> None:
        """
        Create the initial set of bricks for the game level.
        """
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
    
    def _handle_events(self) -> bool:
        """
        Handle pygame events such as quitting the game.
        
        Returns:
            bool: True if game should continue, False if game should quit
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                return False
        return True
    
    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal during iteration
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.increment_bricks_destroyed()
                self.score.add_points(10)
                
        # Check if ball fell below paddle (lose life)
        if self.ball.rect.bottom >= self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game elements to the screen.
        
        Args:
            screen (pygame.Surface): The pygame surface to draw on
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            self.ball.get_position(),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        screen.blit(lives_text, (10, 50))
        
        # Draw game over or win message
        if self.score.is_game_over():
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 0, 0))
            screen.blit(game_over_text, (self.screen_width//2 - 150, self.screen_height//2 - 50))
        elif self.score.is_game_won():
            win_font = pygame.font.Font(None, 72)
            win_text = win_font.render("YOU WIN!", True, (0, 255, 0))
            screen.blit(win_text, (self.screen_width//2 - 100, self.screen_height//2 - 50))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, runs the game loop until the game ends,
        and handles cleanup.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            running = self._handle_events()
            
            # Update game state if game is not over
            if not self.score.is_game_over() and not self.score.is_game_won():
                self._update_game_state()
            
            # Render everything
            self._render(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()