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
    """
    Main game class that orchestrates the Snake game mechanics.
    
    This class manages the game state, handles user input, updates
    game objects, and determines game outcomes.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self._food = Food(
            grid_width=screen_width // segment_size,
            grid_height=screen_height // segment_size,
            segment_size=segment_size
        )
        self._collision = Collision(
            screen_width=screen_width,
            screen_height=screen_height,
            segment_size=segment_size
        )
        
        # Game state variables
        self._game_over = False
        self._score = 0
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method handles the game loop, including event processing,
        updating game state, and rendering the game.
        
        Returns:
            A string indicating the game outcome ("game_over" or "quit")
        """
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            if not self._game_over:
                self._update_game_state()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw_game(screen)
            pygame.display.flip()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        return "game_over" if self._game_over else "quit"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key is pressed
        if key in directions:
            self._snake.change_direction(directions[key])
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Get snake head position
        head_position = self._snake.get_head_position()
        
        # Check for collisions
        if (self._collision.check_collision_with_boundaries(head_position) or
            self._collision.check_collision_with_self(head_position, self._snake.get_segments())):
            self._game_over = True
            return
        
        # Check if snake ate food
        if self._collision.check_collision_with_food(head_position, self._food.get_position()):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.get_segments())
    
    def _draw_game(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))