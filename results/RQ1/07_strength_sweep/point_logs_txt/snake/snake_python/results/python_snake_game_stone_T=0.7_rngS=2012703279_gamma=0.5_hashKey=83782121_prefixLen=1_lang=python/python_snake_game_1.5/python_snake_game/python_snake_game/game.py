"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game loop and components."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with its parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
            initial_speed: Initial speed of the game (frames per second)
        """
        # Game window setup
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._initial_speed = initial_speed
        
        # Initialize game components
        self._snake = Snake(segment_size=segment_size)
        self._food = Food(segment_size=segment_size, 
                         screen_width=screen_width, 
                         screen_height=screen_height)
        self._collision = Collision(segment_size=segment_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as integer
        """
        return self._score
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
        
    def _handle_events(self) -> None:
        """
        Handle Pygame events including keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
                    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_collision(self._snake.segments, self._food.position):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            # Increase speed slightly with each food eaten
            self._speed = min(self._speed + 1, 20)
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake.segments):
            self._game_over = True
            
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(screen, (0, 255, 0), 
                           pygame.Rect(segment[0], segment[1], 
                                     self._segment_size, self._segment_size))
        
        # Draw the food
        pygame.draw.rect(screen, (255, 0, 0), 
                        pygame.Rect(self._food.position[0], self._food.position[1],
                                  self._segment_size, self._segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            screen.blit(game_over_text, (self._screen_width//2 - 150, 
                                       self._screen_height//2 - 50))
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the result of the game ('quit' or 'game_over')
        """
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            self._handle_events()
            self._update_game_state()
            
            # Render everything
            self._render(screen)
            
            # Update the display
            pygame.display.flip()
            
            # Control the frame rate
            clock.tick(self._speed)
            
        # Clean up
        pygame.quit()
        return "game_over" if self._game_over else "quit"