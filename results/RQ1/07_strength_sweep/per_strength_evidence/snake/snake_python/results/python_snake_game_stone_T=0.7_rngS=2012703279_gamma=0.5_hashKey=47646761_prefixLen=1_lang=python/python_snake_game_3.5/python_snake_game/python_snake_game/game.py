"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling game events, updating game state, and determining game outcomes.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the snake game lifecycle.
    
    This class handles game initialization, event processing, game state updates,
    and determines when the game should end.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the game with specified board dimensions.
        
        Args:
            board_width: The width of the game board in pixels
            board_height: The height of the game board in pixels
        """
        self._board_width = board_width
        self._board_height = board_height
        self._snake = Snake()
        self._food = Food(board_width, board_height)
        self._collision = Collision(board_width, board_height)
        self._game_running = False

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and handles game events
        until the game ends.
        
        Returns:
            str: Game outcome message
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._board_width, self._board_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Set up font for displaying messages
        font = pygame.font.Font(None, 36)
        
        # Start the game loop
        self._game_running = True
        game_over = False
        
        while self._game_running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle key presses for snake direction changes
                    if not game_over:
                        if event.key == pygame.K_UP:
                            self._snake.change_direction("UP")
                        elif event.key == pygame.K_DOWN:
                            self._snake.change_direction("DOWN")
                        elif event.key == pygame.K_LEFT:
                            self._snake.change_direction("LEFT")
                        elif event.key == pygame.K_RIGHT:
                            self._snake.change_direction("RIGHT")
                    else:
                        # Restart game on spacebar after game over
                        if event.key == pygame.K_SPACE:
                            self._restart_game()
                            game_over = False
            
            if not game_over:
                # Update game state
                self._snake.move()
                
                # Check for collisions
                collision_result = self._collision.check_collision(self._snake, self._food)
                
                # Handle collision results
                if collision_result == "FOOD":
                    self._snake.grow()
                    self._food.generate_food()
                elif collision_result == "BOUNDARY" or collision_result == "SELF":
                    game_over = True
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.segments:
                pygame.draw.rect(screen, (0, 255, 0), 
                               pygame.Rect(segment[0], segment[1], 10, 10))
            
            # Draw food
            pygame.draw.rect(screen, (255, 0, 0), 
                           pygame.Rect(self._food.position[0], self._food.position[1], 10, 10))
            
            # Display game over message if needed
            if game_over:
                game_over_text = font.render("Game Over! Press SPACE to restart", True, (255, 255, 255))
                screen.blit(game_over_text, (self._board_width//2 - 200, self._board_height//2))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        if game_over:
            return "GAME_OVER"
        else:
            return "EXITED"

    def _restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self._snake.reset()
        self._food.generate_food()