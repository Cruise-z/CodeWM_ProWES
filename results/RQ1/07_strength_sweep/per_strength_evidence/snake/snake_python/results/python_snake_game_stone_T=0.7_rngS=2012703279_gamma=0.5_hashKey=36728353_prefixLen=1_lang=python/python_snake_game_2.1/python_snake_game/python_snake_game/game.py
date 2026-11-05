"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game flow.
    
    This class manages the game state, processes user input,
    updates game entities, and handles game events.
    """
    
    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the game with screen dimensions.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
        """
        self._screen_size = screen_size
        self._segment_size = 20
        self._clock = pygame.time.Clock()
        self._font = pygame.font.Font(None, 36)
        
        # Initialize game entities
        initial_snake_pos = (screen_size[0] // 2, screen_size[1] // 2)
        self._snake = Snake(initial_snake_pos, self._segment_size)
        self._food = Food(screen_size, self._segment_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
    def _handle_input(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input to change snake direction.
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
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_pos = self._snake.get_head_position()
        food_pos = self._food.get_position()
        
        # Check collision with food
        if Collision.check_collision_with_food(head_pos, food_pos):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            
        # Check collision with walls
        if Collision.check_collision_with_walls(
            head_pos, self._screen_size, self._segment_size
        ):
            self._game_over = True
            
        # Check collision with self
        if Collision.check_collision_with_self(self._snake.get_segments()):
            self._game_over = True
            
    def _draw_game(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
            
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press Q to quit.", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2))
            screen.blit(game_over_text, text_rect)
            
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, creates the game window,
        and runs the game loop until the game ends.
        """
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        screen = pygame.display.set_mode(self._screen_size)
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Handle game over
        if self._game_over:
            # Allow player to quit after game over
            while running:
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        running = False
                    elif event.type == pygame.KEYDOWN:
                        if event.key == pygame.K_q:
                            running = False
                            
        pygame.quit()