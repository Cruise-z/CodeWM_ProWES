"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, handling events, and
managing game state transitions.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the game flow and manages game state.
    
    This class handles the main game loop, event processing, and
    coordination between the snake, food, and collision detection systems.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 cell_size: int = 10):
        """
        Initialize the game with screen dimensions and cell size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._screen_width: int = screen_width
        self._screen_height: int = screen_height
        self._cell_size: int = cell_size
        
        # Initialize game components
        self._snake: Snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2)
        )
        self._food: Food = Food(screen_width, screen_height, cell_size)
        self._collision: Collision = Collision(screen_width, screen_height, cell_size)
        
        # Game state
        self._game_over: bool = False
        self._score: int = 0
        
    def _handle_events(self) -> None:
        """
        Process input events from the user.
        
        Handles keyboard input for changing snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for direction changes
                if event.key == pygame.K_UP:
                    self._snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction("RIGHT")
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_wall_collision(self._snake) or
            self._collision.check_self_collision(self._snake)):
            self._game_over = True
            return
        
        # Check if snake ate food
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _draw_game_elements(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements on the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake segments
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Draw food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._cell_size, self._cell_size)
        )
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, runs the game until game over, and handles cleanup.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_elements(screen)
            
            # Update the display
            pygame.display.flip()
            
            # Control the game speed
            clock.tick(10)  # 10 frames per second
        
        # Display game over message
        font = pygame.font.Font(None, 36)
        text = font.render(f"Game Over! Score: {self._score}", True, (255, 255, 255))
        text_rect = text.get_rect(center=(self._screen_width//2, self._screen_height//2))
        
        # Draw game over message
        screen.blit(text, text_rect)
        pygame.display.flip()
        
        # Wait a bit before quitting
        pygame.time.wait(3000)