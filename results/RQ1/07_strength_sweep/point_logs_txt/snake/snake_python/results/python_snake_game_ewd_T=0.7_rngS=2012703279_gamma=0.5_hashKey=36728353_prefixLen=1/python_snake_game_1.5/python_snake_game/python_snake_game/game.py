"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    This class manages the game state, processes user input,
    updates game entities, and handles game events.
    """
    
    def __init__(self, screen_size: Tuple[int, int] = (800, 600), 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            segment_size: The size of each snake segment in pixels
        """
        self._screen_size = screen_size
        self._segment_size = segment_size
        self._grid_size = (
            screen_size[0] // segment_size * segment_size,
            screen_size[1] // segment_size * segment_size
        )
        
        # Initialize game entities
        self._snake = Snake(
            initial_position=(self._grid_size[0] // 2, self._grid_size[1] // 2),
            segment_size=segment_size
        )
        self._food = Food(grid_size=self._grid_size, segment_size=segment_size)
        self._collision = Collision(grid_size=self._grid_size, segment_size=segment_size)
        
        # Game state
        self._running = False
        self._score = 0
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("quit" or "game_over")
        """
        # Initialize pygame display
        pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Game clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Set up event timers
        pygame.time.set_timer(pygame.USEREVENT, 100)  # Snake movement timer
        
        self._running = True
        
        while self._running:
            # Process events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                    return "quit"
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
                elif event.type == pygame.USEREVENT:
                    if not self._game_over:
                        self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            clock.tick(60)  # 60 FPS
            
        return "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        if self._game_over:
            return
            
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Update snake direction if valid key was pressed
        if key in direction_map:
            self._snake.change_direction(direction_map[key])
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Get snake head position
        head_position = self._snake.get_position()
        
        # Check for collisions
        if self._collision.check_wall_collision(head_position):
            self._game_over = True
            return
            
        if self._collision.check_self_collision(head_position, self._snake.get_segments()):
            self._game_over = True
            return
            
        # Check for food collision
        if self._collision.check_food_collision(head_position, self._food.get_position()):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 1
            
            # Generate new food
            self._food.generate_food(self._snake.get_segments())
    
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Fill screen with black background
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            pygame.display.get_surface(),
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        pygame.display.get_surface().blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2))
            pygame.display.get_surface().blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over