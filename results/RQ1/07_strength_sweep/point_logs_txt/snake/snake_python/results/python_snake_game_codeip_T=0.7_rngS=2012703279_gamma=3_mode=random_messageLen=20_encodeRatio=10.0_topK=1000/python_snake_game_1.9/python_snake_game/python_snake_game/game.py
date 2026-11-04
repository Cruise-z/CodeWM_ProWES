"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game logic.
    
    This class manages the game state, including the snake, food,
    and collision detection, and controls the game loop.
    """
    
    def __init__(
        self,
        board_width: int = 20,
        board_height: int = 15,
        initial_snake_position: Tuple[int, int] = (10, 10),
        game_speed: int = 100
    ):
        """
        Initialize the game with default parameters.
        
        Args:
            board_width: Width of the game board in grid units
            board_height: Height of the game board in grid units
            initial_snake_position: Initial position of the snake's head
            game_speed: Delay between game ticks in milliseconds
        """
        self._board_width = board_width
        self._board_height = board_height
        self._game_speed = game_speed
        
        # Initialize game objects
        self._snake = Snake(initial_snake_position)
        self._food = Food(board_width, board_height)
        self._game_over = False
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (board_width * 20, board_height * 20)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        try:
            # Main game loop
            while not self._game_over:
                # Handle events
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        self._game_over = True
                    elif event.type == pygame.KEYDOWN:
                        self._handle_keydown(event.key)
                
                # Update game state
                self._update()
                
                # Render the game
                self._render()
                
                # Control game speed
                self._clock.tick(self._game_speed)
            
            # Clean up pygame
            pygame.quit()
            return "Game completed successfully"
            
        except Exception as e:
            pygame.quit()
            raise e
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if Collision.check_snake_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
        
        # Check for game over conditions
        if Collision.check_game_over(
            self._snake, 
            self._board_width, 
            self._board_height
        ):
            self._game_over = True
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * 20, 
                    segment[1] * 20, 
                    20, 
                    20
                )
            )
        
        # Draw the food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                self._food.position[0] * 20, 
                self._food.position[1] * 20, 
                20, 
                20
            )
        )
        
        # Update the display
        pygame.display.flip()
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset(self._board_width, self._board_height)
        self._game_over = False